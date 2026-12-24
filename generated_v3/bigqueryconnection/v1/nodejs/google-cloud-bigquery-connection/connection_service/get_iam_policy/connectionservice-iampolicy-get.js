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

// [START bigqueryconnection_v1_connectionservice_iampolicy_get]

const {ConnectionServiceClient} = require('@google-cloud/bigquery-connection');
const {status} = require('@grpc/grpc-js');

const client = new ConnectionServiceClient();

/**
 * Use the getIamPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The BigQuery location of the connection (for example, 'us' or 'us-central1').
 * @param {string} connectionId - The ID of the BigQuery connection.
 */
async function getIamPolicy(projectId, locationId, connectionId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/connections/${connectionId}`;
    const request = {
      resource,
    };

    const [policy] = await client.getIamPolicy(request);

    console.log(`Retrieved IAM policy for ${resource}:`);
    for (const binding of policy.bindings || []) {
      console.log(`Role: ${binding.role}`);
      for (const member of binding.members || []) {
        console.log(`  Member: ${member}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GetIamPolicy request failed for connection ${connectionId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END bigqueryconnection_v1_connectionservice_iampolicy_get]

module.exports = { getIamPolicy };