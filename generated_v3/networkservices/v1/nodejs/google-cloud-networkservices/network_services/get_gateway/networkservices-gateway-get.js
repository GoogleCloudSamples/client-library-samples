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

// [START networkservices_v1_networkservices_gateway_get]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Retrieves a Network Services Gateway resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the gateway is deployed (for example, 'global')
 * @param {string} gatewayId - The identifier of the existing Gateway resource to retrieve (for example, 'example-gateway-id')
 */
async function getGateway(projectId, locationId, gatewayId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/gateways/${gatewayId}`;

    const [gateway] = await client.getGateway({name});

    console.log(`Gateway ID: ${gateway.name}`);
    if (gateway.createTime && gateway.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(gateway.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Ports: ${gateway.ports ? gateway.ports.join(', ') : 'none'}`);
    console.log(`Scope: ${gateway.scope || 'none'}`);
    console.log(`Type: ${gateway.type}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Gateway resource not found (projectId=${projectId}, locationId=${locationId}, gatewayId=${gatewayId}): ${err.details || err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Access denied for Gateway resource (projectId=${projectId}, locationId=${locationId}, gatewayId=${gatewayId}): ${err.details || err.message}`);
    } else {
      console.error(`error: RPC getGateway failed (projectId=${projectId}, locationId=${locationId}, gatewayId=${gatewayId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGateway };
// [END networkservices_v1_networkservices_gateway_get]