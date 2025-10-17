<template>
    <div>
        <String
            label="OrderId"
            v-model="value.orderId"
            :editMode="editMode"
        />
        <String
            label="FoodId"
            v-model="value.foodId"
            :editMode="editMode"
        />
        <String
            label="CustomerId"
            v-model="value.customerId"
            :editMode="editMode"
        />
        <String
            label="Status"
            v-model="value.status"
            :editMode="editMode"
        />
        <v-row class="ma-0 pa-0">
            <v-spacer></v-spacer>
            <v-btn width="64px" color="primary" @click="save">
                저장
            </v-btn>
        </v-row>
    </div>
</template>


<script>
import BaseEntity from './base-ui/BaseEntity.vue'

export default {
    name: 'Cooking',
    mixins:[BaseEntity],
    components:{
    },
    
    data: () => ({
        path: "cookings",
        value: {
        }
    }),
    created(){
    },
    computed:{
    },
    methods: {
    },
}
</script>
