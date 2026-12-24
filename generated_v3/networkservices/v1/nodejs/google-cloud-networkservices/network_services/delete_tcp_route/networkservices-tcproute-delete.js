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

// [START networkservices_v1_networkservices_tcproute_delete]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the deleteTcpRoute method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} tcpRouteId - The ID of the TcpRoute to delete (for example, 'example-tcp-route'). This is caller-chosen during route creation or read from an existing TcpRoute resource.
 */
async function deleteTcpRoute(projectId, locationId, tcpRouteId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/tcpRoutes/${tcpRouteId}`;

    const [operation] = await client.deleteTcpRoute({name});
    await operation.promise();

    console.log(`Deleted TCP route successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: TCP route not found (project_id=${projectId}, location=${locationId}, tcp_route_id=${tcpRouteId}): ${err.message}`
      );
    } else if (err.code) {
      console.error(
        `error: Google API error code ${err.code} (project_id=${projectId}, location=${locationId}, tcp_route_id=${tcpRouteId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteTcpRoute };
// [END networkservices_v1_networkservices_tcproute_delete]