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

// [START cloudasset_v1_assetservice_savedqueries_list]
'use strict';

const {AssetServiceClient} = require('@google-cloud/asset');
const {status} = require('@grpc/grpc-js');

const client = new AssetServiceClient();

/**
 * Lists saved queries in a Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listSavedQueries(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const request = {
      parent,
    };

    const [savedQueries] = await client.listSavedQueries(request);

    console.log(`Retrieved ${savedQueries.length} saved queries for parent: ${parent}`);
    for (const savedQuery of savedQueries) {
      console.log(`Saved Query Name: ${savedQuery.name}`);
      console.log(`Description: ${savedQuery.description || 'No description provided'}`);
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied listing saved queries for project ${projectId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: project resource not found for project ${projectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument listing saved queries for project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: failed to list saved queries for project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSavedQueries };
// [END cloudasset_v1_assetservice_savedqueries_list]