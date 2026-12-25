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

// [START dataplex_v1_catalogservice_aspecttypes_list]
'use strict';

const {CatalogServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new CatalogServiceClient();

/**
 * Lists Dataplex aspect types in a project and location.
 *
 * @param {string} locationId - The Google Cloud region or 'global' location where the aspect types reside (for example, 'us-central1' or 'global').
 * @param {string} projectId - The Google Cloud project ID containing the aspect types.
 */
async function listAspectTypes(locationId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
    };

    // Retrieve all aspect types within the specified parent resource
    const [aspectTypes] = await client.listAspectTypes(request);

    console.log(`Retrieved ${aspectTypes.length} aspect type(s):`);
    for (const aspectType of aspectTypes) {
      console.log(`- Name: ${aspectType.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: specified location not found (project_id=${projectId}, location=${locationId})`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing (project_id=${projectId}, location=${locationId})`);
    } else if (err.code) {
      console.error(`error: API error (project_id=${projectId}, location=${locationId}, status=${err.code}): ${err.message}`);
    } else {
      console.error(`error: unexpected error (project_id=${projectId}, location=${locationId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { listAspectTypes };
// [END dataplex_v1_catalogservice_aspecttypes_list]