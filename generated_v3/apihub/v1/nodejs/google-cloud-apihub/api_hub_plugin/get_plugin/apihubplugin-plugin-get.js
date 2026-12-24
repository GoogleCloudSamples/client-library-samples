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

// [START apihub_v1_apihubplugin_plugin_get]
'use strict';

const {ApiHubPluginClient} = require('@google-cloud/apihub');

const client = new ApiHubPluginClient();

/**
 * Retrieves details of an API Hub plugin.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} pluginId - The ID of the plugin to retrieve.
 */
async function getPlugin(projectId, locationId, pluginId) {
  const name = `projects/${projectId}/locations/${locationId}/plugins/${pluginId}`;

  const request = {
    name,
  };

  try {
    const [response] = await client.getPlugin(request);

    const createDate = response.createTime?.seconds
      ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
      : 'N/A';

    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Creation Date: ${createDate}`);
    console.log(`Ownership Type: ${response.ownershipType || 'N/A'}`);
    console.log(`Plugin Category: ${response.pluginCategory || 'N/A'}`);
    console.log(`State: ${response.state || 'N/A'}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve plugin (project_id=${projectId}, location_id=${locationId}, plugin_id=${pluginId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {getPlugin};
// [END apihub_v1_apihubplugin_plugin_get]