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

// [START ces_v1_toolservice_retrieve_tool_schema]
'use strict';

const {ToolServiceClient} = require('@google-cloud/ces');

const client = new ToolServiceClient({fallback: 'rest'});

/**
 * Retrieves the input and output schema for a CES tool.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'us-central1').
 * @param {string} appId - ID of the App (for example, 'example-app-id').
 * @param {string} toolId - The ID of the tool to retrieve the schema for.
 */
async function retrieveToolSchema(projectId, locationId, appId, toolId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const tool = `projects/${projectId}/locations/${locationId}/apps/${appId}/tools/${toolId}`;

    const request = {
      parent,
      tool,
    };

    const [response] = await client.retrieveToolSchema(request);
    console.log('Retrieved tool schema successfully:');
    console.log(JSON.stringify(response, null, 2));
  } catch (err) {
    console.error(
      `error: failed to retrieve tool schema (projectId=${projectId}, locationId=${locationId}, appId=${appId}, toolId=${toolId}): ${err.message || err}`
    );
    throw err;
  }
}

module.exports = {retrieveToolSchema};
// [END ces_v1_toolservice_retrieve_tool_schema]