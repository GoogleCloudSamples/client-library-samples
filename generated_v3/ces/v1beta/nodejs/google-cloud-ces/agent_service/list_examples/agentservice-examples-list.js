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

// [START ces_v1beta_agentservice_examples_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;

const client = new AgentServiceClient();

/**
 * Lists examples in a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} appId - The ID of the app whose examples are to be listed.
 */
async function listExamples(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [examples] = await client.listExamples(request);
    for (const example of examples) {
      console.log(`Example name: ${example.name}`);
      console.log(`Display name: ${example.displayName}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to list examples for project=${projectId}, location=${locationId}, app=${appId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listExamples };
// [END ces_v1beta_agentservice_examples_list]