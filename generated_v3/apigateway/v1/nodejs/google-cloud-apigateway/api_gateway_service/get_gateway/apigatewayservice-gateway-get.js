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

// [START apigateway_v1_apigatewayservice_gateway_get]
'use strict';

const {ApiGatewayServiceClient} = require('@google-cloud/api-gateway');
const {status} = require('@grpc/grpc-js');

const client = new ApiGatewayServiceClient();

/**
 * Retrieves details of a single API Gateway.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the gateway is located (for example, 'us-central1').
 * @param {string} gatewayId - The caller-assigned identifier of the Gateway.
 */
async function getGateway(projectId, locationId, gatewayId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/gateways/${gatewayId}`;

    const request = {
      name,
    };

    const [gateway] = await client.getGateway(request);

    console.log(`Gateway name: ${gateway.name}`);
    console.log(`Gateway state: ${gateway.state}`);
    console.log(`Default hostname: ${gateway.defaultHostname}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Gateway resource not found (projectId=${projectId}, locationId=${locationId}, gatewayId=${gatewayId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing gateway (projectId=${projectId}, locationId=${locationId}, gatewayId=${gatewayId}): ${err.message}`);
    } else {
      console.error(`error: Error retrieving gateway (projectId=${projectId}, locationId=${locationId}, gatewayId=${gatewayId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGateway };
// [END apigateway_v1_apigatewayservice_gateway_get]