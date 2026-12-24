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

// [START cloudasset_v1_assetservice_savedquery_delete]
'use strict';

const {AssetServiceClient} = require('@google-cloud/asset');
const {status} = require('@grpc/grpc-js');

const client = new AssetServiceClient();

/**
 * Use the deleteSavedQuery method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} savedQueryId - The client-assigned ID of the saved query to delete.
 */
async function deleteSavedQuery(projectId, savedQueryId) {
  const name = `projects/${projectId}/savedQueries/${savedQueryId}`;

  try {
    const request = {
      name,
    };

    await client.deleteSavedQuery(request);
    console.log(`Deleted saved query: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Saved query not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while attempting to delete: ${name}`);
    } else {
      console.error(`Failed to delete saved query: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSavedQuery };
// [END cloudasset_v1_assetservice_savedquery_delete]