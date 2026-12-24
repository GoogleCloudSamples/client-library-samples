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

// [START apigateway_v1_apigatewayservice_apiconfigs_list]
'use strict';

const {ApiGatewayServiceClient} = require('@google-cloud/api-gateway');
const {status} = require('@grpc/grpc-js');

const client = new ApiGatewayServiceClient();

/**
 * Lists API configs for an API Gateway API.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} apiId - The API ID. Caller-specified when creating the API.
 */
async function listApiConfigs(projectId, apiId) {
  try {
    const parent = `projects/${projectId}/locations/global/apis/${apiId}`;
    const [apiConfigs] = await client.listApiConfigs({
      parent,
    });

    for (const config of apiConfigs) {
      console.log(`Config Name: ${config.name}`);
      console.log(`Display Name: ${config.displayName}`);
      console.log(`State: ${config.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: API not found for project=${projectId}, api=${apiId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, api=${apiId}: ${err.message}`);
    } else {
      console.error(`error: listApiConfigs failed for project=${projectId}, api=${apiId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listApiConfigs };
// [END apigateway_v1_apigatewayservice_apiconfigs_list]