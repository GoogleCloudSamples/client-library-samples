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

// [START bigqueryconnection_v1_connectionservice_set_iam_policy]

const {ConnectionServiceClient} = require('@google-cloud/bigquery-connection');
const {status} = require('@grpc/grpc-js');

const client = new ConnectionServiceClient();

/**
 * Use the setIamPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID for the connection.
 * @param {string} connectionId - The ID of the BigQuery connection.
 */
async function setIamPolicy(projectId, locationId, connectionId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/connections/${connectionId}`;

    // Retrieve the existing policy to preserve the etag and avoid race conditions.
    const [currentPolicy] = await client.getIamPolicy({resource});

    const policy = {
      etag: currentPolicy.etag,
      bindings: [
        ...(currentPolicy.bindings || []),
        {
          role: 'roles/bigquery.connectionUser',
          members: [
            `serviceAccount:${projectId}-compute@developer.gserviceaccount.com`,
          ],
        },
      ],
    };

    const [response] = await client.setIamPolicy({
      resource,
      policy,
    });

    console.log(`Updated IAM policy for connection: ${resource}`);
    console.log(`Current policy etag: ${response.etag}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Failed to set IAM policy for connection ${connectionId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigqueryconnection_v1_connectionservice_set_iam_policy]

module.exports = { setIamPolicy };