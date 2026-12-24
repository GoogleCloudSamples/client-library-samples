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

// [START apihub_v1_apihubplugin_plugininstance_update]
'use strict';

const {ApiHubPluginClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Updates a plugin instance in API Hub.
 *
 * @param {string} projectId Google Cloud project ID.
 * @param {string} locationId API Hub location ID (for example, 'global').
 * @param {string} pluginId Plugin ID.
 * @param {string} pluginInstanceId Plugin instance ID.
 */
async function updatePluginInstance(projectId, locationId, pluginId, pluginInstanceId) {
  const client = new ApiHubPluginClient();

  try {
    const pluginInstance = {
      name: `projects/${projectId}/locations/${locationId}/plugins/${pluginId}/instances/${pluginInstanceId}`,
      displayName: 'Example Updated Plugin Instance',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updatePluginInstance({
      pluginInstance,
      updateMask,
    });

    console.log(`Updated plugin instance: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Plugin instance not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to update plugin instance: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {updatePluginInstance};
// [END apihub_v1_apihubplugin_plugininstance_update]