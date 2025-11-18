import { useEffect, useState } from 'react'
import { Grid, Paper, Typography, Box } from '@mui/material'
import api from '../services/api'

interface DashboardStats {
  totalOrders: number
  ordersByStatus: Record<string, number>
  ordersInTransit: number
  lowStockItems: number
  totalInventoryValue: number
}

const Dashboard = () => {
  const [stats, setStats] = useState<DashboardStats | null>(null)

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const response = await api.get('/dashboard/stats')
        setStats(response.data.data)
      } catch (error) {
        console.error('Failed to fetch dashboard stats:', error)
      }
    }
    fetchStats()
  }, [])

  if (!stats) {
    return <Typography>Loading...</Typography>
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>
        Dashboard
      </Typography>
      <Grid container spacing={3}>
        <Grid item xs={12} sm={6} md={3}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Total Orders</Typography>
            <Typography variant="h4">{stats.totalOrders}</Typography>
          </Paper>
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Orders in Transit</Typography>
            <Typography variant="h4">{stats.ordersInTransit}</Typography>
          </Paper>
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Low Stock Items</Typography>
            <Typography variant="h4">{stats.lowStockItems}</Typography>
          </Paper>
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Inventory Value</Typography>
            <Typography variant="h4">${stats.totalInventoryValue}</Typography>
          </Paper>
        </Grid>
      </Grid>
    </Box>
  )
}

export default Dashboard

