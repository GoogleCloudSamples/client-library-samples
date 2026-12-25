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

// [START apihub_v1_apihubplugin_plugininstance_get]
'use strict';

const {ApiHubPluginClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves an API Hub plugin instance.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - Google Cloud region (for example, 'us-central1').
 * @param {string} pluginId - API Hub plugin identifier (for example, 'example-plugin-id').
 * @param {string} instanceId - API Hub plugin instance identifier (for example, 'example-instance-id').
 */
async function getPluginInstance(projectId, locationId, pluginId, instanceId) {
  const client = new ApiHubPluginClient();

  const name = `projects/${projectId}/locations/${locationId}/plugins/${pluginId}/instances/${instanceId}`;

  try {
    const [pluginInstance] = await client.getPluginInstance({name});

    console.log(`Resource ID: ${pluginInstance.name}`);
    if (pluginInstance.displayName) {
      console.log(`Display Name: ${pluginInstance.displayName}`);
    }
    if (pluginInstance.createTime && pluginInstance.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(pluginInstance.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (pluginInstance.state) {
      console.log(`State: ${pluginInstance.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: plugin instance not found: ${name} (project=${projectId}, location=${locationId}, plugin=${pluginId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing plugin instance ${name} (project=${projectId}, location=${locationId}, plugin=${pluginId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failed to retrieve plugin instance ${name} (project=${projectId}, location=${locationId}, plugin=${pluginId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getPluginInstance};
// [END apihub_v1_apihubplugin_plugininstance_get]