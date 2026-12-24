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

// [START locationfinder_v1_cloudlocationfinder_cloudlocations_search]
'use strict';

const {CloudLocationFinderClient} = require('@google-cloud/locationfinder');
const {status} = require('@grpc/grpc-js');

const client = new CloudLocationFinderClient();

/**
 * Use the searchCloudLocations method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} cloudLocationId - The identifier of the source cloud location (for example, 'us-central1' or 'aws-us-east-1'). This is a server-managed resource ID discoverable via ListCloudLocations.
 */
async function searchCloudLocations(projectId, locationId, cloudLocationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const sourceCloudLocation = `projects/${projectId}/locations/${locationId}/cloudLocations/${cloudLocationId}`;

    const request = {
      parent,
      sourceCloudLocation,
    };

    const [response] = await client.searchCloudLocations(request);

    console.log('Search results:');
    for (const location of response) {
      console.log(`- Cloud location: ${location.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for project=${projectId}, location=${locationId}, cloudLocation=${cloudLocationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project=${projectId}, location=${locationId}, cloudLocation=${cloudLocationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, cloudLocation=${cloudLocationId}: ${err.message}`);
    } else {
      console.error(`error: API error for project=${projectId}, location=${locationId}, cloudLocation=${cloudLocationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { searchCloudLocations };
// [END locationfinder_v1_cloudlocationfinder_cloudlocations_search]