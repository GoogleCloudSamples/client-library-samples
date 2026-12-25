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

// [START ces_v1_toolservice_retrieve_tools]
'use strict';

const {ToolServiceClient} = require('@google-cloud/ces');

const client = new ToolServiceClient();

/**
 * Retrieves the list of tools included in a CES toolset.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'us')
 * @param {string} appId - ID of the App (for example, 'example-app-id'). Sourced from an existing App resource.
 * @param {string} toolsetId - ID of the Toolset (for example, 'example-toolset-id'). Sourced from an existing Toolset resource.
 */
async function retrieveTools(projectId, locationId, appId, toolsetId) {
  try {
    const toolset = `projects/${projectId}/locations/${locationId}/apps/${appId}/toolsets/${toolsetId}`;
    const request = {
      toolset,
    };

    const [response] = await client.retrieveTools(request);

    console.log(`Successfully retrieved tools for ${toolset}`);
    if (response.tools) {
      for (const tool of response.tools) {
        console.log(`- ${tool.name || tool.displayName || 'Tool'}`);
      }
    }
  } catch (err) {
    console.error(
      `error: failed to retrieve tools for project=${projectId} location=${locationId} app=${appId} toolset=${toolsetId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { retrieveTools };
// [END ces_v1_toolservice_retrieve_tools]