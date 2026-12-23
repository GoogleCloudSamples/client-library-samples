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

// [START networkservices_v1_networkservices_grpcroute_update]

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Updates a GrpcRoute resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the GrpcRoute resource (for example, 'global').
 * @param {string} grpcRouteId - The identifier of the existing GrpcRoute to update.
 */
async function updateGrpcRoute(projectId, locationId, grpcRouteId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/grpcRoutes/${grpcRouteId}`;
    const [existingRoute] = await client.getGrpcRoute({name});

    const grpcRoute = {
      ...existingRoute,
      name,
      description: 'Updated gRPC route description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateGrpcRoute({
      grpcRoute,
      updateMask,
    });

    const [response] = await operation.promise();
    console.log(`Updated gRPC route: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateGrpcRoute request failed for gRPC route ${grpcRouteId} in location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1_networkservices_grpcroute_update]

module.exports = { updateGrpcRoute };