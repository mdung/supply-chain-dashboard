import React, { createContext, useContext, useEffect, useState, ReactNode } from 'react'
import SockJS from 'sockjs-client'
import { Client, IMessage } from '@stomp/stompjs'

interface WebSocketContextType {
  connected: boolean
  sendNotification: (destination: string, body: any) => void
  subscribe: (destination: string, callback: (message: IMessage) => void) => () => void
}

const WebSocketContext = createContext<WebSocketContextType | undefined>(undefined)

export const WebSocketProvider: React.FC<{ children: ReactNode }> = ({ children }) => {
  const [connected, setConnected] = useState(false)
  const [stompClient, setStompClient] = useState<Client | null>(null)

  useEffect(() => {
    const client = new Client({
      webSocketFactory: () => new SockJS('http://localhost:8080/ws') as any,
      reconnectDelay: 5000,
      heartbeatIncoming: 4000,
      heartbeatOutgoing: 4000,
      onConnect: () => {
        setConnected(true)
      },
      onDisconnect: () => {
        setConnected(false)
      },
      onStompError: (frame) => {
        console.error('STOMP error:', frame)
      },
    })

    client.activate()
    setStompClient(client)

    return () => {
      if (client.active) {
        client.deactivate()
      }
    }
  }, [])

  const sendNotification = (destination: string, body: any) => {
    if (stompClient && connected) {
      stompClient.publish({ destination, body: JSON.stringify(body) })
    }
  }

  const subscribe = (destination: string, callback: (message: IMessage) => void) => {
    if (stompClient && connected) {
      const subscription = stompClient.subscribe(destination, callback)
      return () => subscription.unsubscribe()
    }
    return () => {}
  }

  return (
    <WebSocketContext.Provider value={{ connected, sendNotification, subscribe }}>
      {children}
    </WebSocketContext.Provider>
  )
}

export const useWebSocket = () => {
  const context = useContext(WebSocketContext)
  if (context === undefined) {
    throw new Error('useWebSocket must be used within a WebSocketProvider')
  }
  return context
}

