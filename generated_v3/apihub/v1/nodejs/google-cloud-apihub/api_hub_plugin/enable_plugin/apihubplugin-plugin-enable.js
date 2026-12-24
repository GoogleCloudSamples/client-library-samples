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

// [START apihub_v1_apihubplugin_enable_plugin]
'use strict';

const {ApiHubPluginClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Enables a plugin in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} pluginId - The identifier of the plugin to enable (for example, 'system-spectral-linting').
 */
async function enablePlugin(projectId, locationId, pluginId) {
  const client = new ApiHubPluginClient();

  try {
    const name = `projects/${projectId}/locations/${locationId}/plugins/${pluginId}`;

    const request = {
      name,
    };

    const [response] = await client.enablePlugin(request);
    console.log(`Plugin enabled: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Plugin not found (projectId=${projectId}, locationId=${locationId}, pluginId=${pluginId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Plugin precondition failed (projectId=${projectId}, locationId=${locationId}, pluginId=${pluginId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, locationId=${locationId}, pluginId=${pluginId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to enable plugin (projectId=${projectId}, locationId=${locationId}, pluginId=${pluginId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = {enablePlugin};
// [END apihub_v1_apihubplugin_enable_plugin]