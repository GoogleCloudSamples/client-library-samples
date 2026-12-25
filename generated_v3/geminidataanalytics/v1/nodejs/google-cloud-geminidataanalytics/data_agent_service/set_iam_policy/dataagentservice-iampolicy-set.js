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

// [START geminidataanalytics_v1_dataagentservice_set_iam_policy]
'use strict';

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics').v1;

const client = new DataAgentServiceClient();

/**
 * Sets the IAM policy for a DataAgent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} dataAgentId - The ID of the DataAgent.
 */
async function setIamPolicy(projectId, locationId, dataAgentId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/dataAgents/${dataAgentId}`;

    // Fetch existing policy to preserve etag and current bindings during update
    const [existingPolicy] = await client.getIamPolicy({resource});

    const policy = {
      etag: existingPolicy.etag,
      bindings: [
        ...(existingPolicy.bindings || []),
        {
          role: 'roles/viewer',
          members: [
            `serviceAccount:${projectId}@appspot.gserviceaccount.com`,
          ],
        },
      ],
    };

    const updateMask = {
      paths: ['bindings'],
    };

    const request = {
      resource,
      policy,
      updateMask,
    };

    const [response] = await client.setIamPolicy(request);
    const etag = response.etag ? Buffer.from(response.etag).toString('base64') : '';
    console.log(`Resource ID: ${resource}`);
    console.log(`Bindings count: ${response.bindings ? response.bindings.length : 0}`);
    console.log(`Policy etag: ${etag}`);
    console.log(`Policy version: ${response.version ?? 0}`);
  } catch (err) {
    console.error(
      `error: Failed to set IAM policy for project=${projectId}, location=${locationId}, dataAgentId=${dataAgentId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { setIamPolicy };
// [END geminidataanalytics_v1_dataagentservice_set_iam_policy]