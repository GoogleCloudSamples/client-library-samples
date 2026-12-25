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

// [START apihub_v1_apihubplugin_plugin_delete]
'use strict';

const {ApiHubPluginClient} = require('@google-cloud/apihub');

const client = new ApiHubPluginClient();

/**
 * Deletes a user-owned plugin from API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} pluginId - The ID of the user-owned plugin to delete (for example, 'example-plugin').
 */
async function deletePlugin(projectId, locationId, pluginId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/plugins/${pluginId}`;

    const [operation] = await client.deletePlugin({name});
    await operation.promise();

    console.log(`Plugin deleted: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete plugin (project=${projectId}, location=${locationId}, plugin=${pluginId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deletePlugin };
// [END apihub_v1_apihubplugin_plugin_delete]