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

// [START ces_v1beta_toolservice_retrieve_tools]
'use strict';

const {ToolServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new ToolServiceClient();

/**
 * Use the retrieveTools method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the CES App and Toolset reside (for example, 'us-central1').
 * @param {string} appId - The ID of the CES App that owns the toolset.
 * @param {string} toolsetId - The ID of the Toolset to retrieve tools from.
 */
async function retrieveTools(projectId, locationId, appId, toolsetId) {
  const toolset = `projects/${projectId}/locations/${locationId}/apps/${appId}/toolsets/${toolsetId}`;

  try {
    const request = {
      toolset,
    };

    const [response] = await client.retrieveTools(request);

    console.log(`Retrieved tools for ${toolset}:`);
    if (response.tools && response.tools.length > 0) {
      for (const tool of response.tools) {
        console.log(`- Tool: ${tool.name}`);
      }
    } else {
      console.log('No tools found in the specified toolset.');
    }

    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Toolset not found: ${toolset}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing toolset: ${toolset}`);
    } else {
      console.error(`error: API error retrieving tools for ${toolset}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { retrieveTools };
// [END ces_v1beta_toolservice_retrieve_tools]