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

// [START networkservices_v1_networkservices_grpcroutes_list]

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Lists gRPC routes in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global' or a regional location).
 */
async function listGrpcRoutes(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [grpcRoutes] = await client.listGrpcRoutes(request);

    if (grpcRoutes.length === 0) {
      console.log('No gRPC routes found.');
      return;
    }

    for (const route of grpcRoutes) {
      console.log(`Route: ${route.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent project and location exist and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListGrpcRoutes request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_networkservices_grpcroutes_list]

module.exports = { listGrpcRoutes };