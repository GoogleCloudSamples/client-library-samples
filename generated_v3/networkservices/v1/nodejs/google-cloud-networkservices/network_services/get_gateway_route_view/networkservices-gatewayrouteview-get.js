/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START networkservices_v1_networkservices_gatewayrouteview_get]

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the getGatewayRouteView method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the Gateway and RouteView are located.
 * @param {string} gatewayId - The ID of the Gateway associated with the route view.
 * @param {string} routeViewId - The server-generated ID of the GatewayRouteView to retrieve.
 */
async function getGatewayRouteView(projectId, locationId, gatewayId, routeViewId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/gateways/${gatewayId}/routeViews/${routeViewId}`;

    const [routeView] = await client.getGatewayRouteView({name});

    console.log(`Retrieved GatewayRouteView: ${routeView.name}`);
    return routeView;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: getGatewayRouteView request failed for route view ${routeViewId} in gateway ${gatewayId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_networkservices_gatewayrouteview_get]

module.exports = { getGatewayRouteView };