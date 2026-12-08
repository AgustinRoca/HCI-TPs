<template xmlns:v-slot="http://www.w3.org/1999/XSL/Transform">
    <v-container class="ma-0 pa-0" id="dispositivos-component">

        <!--
        <v-layout row class="my-5">
            <div class="tituloDispostivos">Dispositivos</div>
            <v-btn small class="filtroDispositivos" @click="ordenarPor()">
                <v-icon left small>mdi-folder</v-icon>
                <span class="class caption upperrcase">Filtrar por nombre</span>
            </v-btn>
        </v-layout>
        -->

        <dispositivos-component ref="dispositivosComponentModal" v-bind:is-favs="true" v-bind:is-room="false"></dispositivos-component>
    </v-container>
</template>


<script>
    import dispositivosComponent from '../components/base/DispositivosComponent'

    export default {
        name: 'Favorites',
        components: { dispositivosComponent },
        methods: {
            sendFilter(filter){
                this.$refs.dispositivosComponentModal.sendFilter(filter);
            }
        },
    }

</script>

