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

// [START geminidataanalytics_v1alpha_dataagentservice_dataagentsync_create]
'use strict';

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics').v1alpha;

const client = new DataAgentServiceClient();

/**
 * Creates a data agent synchronously in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the data agent (for example, 'global' or 'us-central1').
 * @param {string} dataAgentId - The ID of the data agent to create.
 */
async function createDataAgentSync(projectId, locationId, dataAgentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const dataAgent = {
      displayName: 'Example Data Agent',
      description: 'An example data agent for analytics.',
    };

    const request = {
      parent,
      dataAgentId,
      dataAgent,
    };

    const [response] = await client.createDataAgentSync(request);
    console.log(`Created data agent: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createTime = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation Date: ${createTime}`);
    }
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
  } catch (err) {
    console.error(
      `error: failed to create data agent (projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createDataAgentSync };
// [END geminidataanalytics_v1alpha_dataagentservice_dataagentsync_create]