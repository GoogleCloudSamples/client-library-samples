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

// [START apihub_v1_apihubplugin_plugin_create]

const {ApiHubPluginClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubPluginClient();

/**
 * Creates a plugin in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where API Hub is located (for example, 'us-central1').
 * @param {string} pluginId - The caller-chosen ID to use for the plugin resource.
 */
async function createPlugin(projectId, locationId, pluginId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const plugin = {
      displayName: 'Example Plugin',
      description: 'An example plugin for API Hub',
      pluginCategory: 'API_GATEWAY',
      actionsConfig: [
        {
          id: 'example-action',
          displayName: 'Example Action',
          description: 'An example action description',
          triggerMode: 'NON_API_HUB_MANAGED',
        },
      ],
    };

    const request = {
      parent,
      pluginId,
      plugin,
    };

    const [response] = await client.createPlugin(request);
    console.log(`Created plugin: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the plugin ID is unique or delete the existing resource: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreatePlugin request failed for plugin ${pluginId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END apihub_v1_apihubplugin_plugin_create]

module.exports = { createPlugin };