<script setup>
import {
  VerticalNavLink,
  VerticalNavSectionTitle,
} from '@layouts'
</script>

<template>
    <ul>
        <VerticalNavSectionTitle :item="{ heading: 'Order' }" />
        <VerticalNavLink
            :item="{
                title: 'Order',
                to: '/orders',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: 'Store' }" />
        <VerticalNavLink
            :item="{
                title: 'Cooking',
                to: '/cookings',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: 'Rider' }" />
        <VerticalNavLink
            :item="{
                title: 'Deilvery',
                to: '/deilveries',
            }"
        />
    </ul>
</template>
