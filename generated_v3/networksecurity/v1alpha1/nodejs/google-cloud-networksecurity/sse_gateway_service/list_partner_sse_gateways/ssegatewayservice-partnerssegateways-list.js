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

// [START networksecurity_v1alpha1_ssegatewayservice_partnerssegateways_list]

const {v1alpha1} = require('@google-cloud/network-security');
const {status} = require('@grpc/grpc-js');

const SSEGatewayServiceClient =
  v1alpha1.SSEGatewayServiceClient ||
  v1alpha1.SseGatewayServiceClient ||
  v1alpha1.SSEGatewayClient ||
  v1alpha1.SseGatewayClient;
const client = new SSEGatewayServiceClient();

/**
 * Lists partner SSE gateways in a specified Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region.
 */
async function listPartnerSseGateways(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const listPartnerSSEGateways = (
      client.listPartnerSSEGateways || client.listPartnerSseGateways
    ).bind(client);

    const [response] = await listPartnerSSEGateways(request);
    const gateways = Array.isArray(response)
      ? response
      : response?.partnerSseGateways ||
        response?.partnerSSEGateways ||
        response?.partner_sse_gateways ||
        [];

    if (gateways.length === 0) {
      console.log(`No partner SSE gateways found in location ${locationId}.`);
    } else {
      for (const gateway of gateways) {
        console.log(`Partner SSE Gateway: ${gateway.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the project ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListPartnerSSEGateways request failed for location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END networksecurity_v1alpha1_ssegatewayservice_partnerssegateways_list]

module.exports = { listPartnerSseGateways };