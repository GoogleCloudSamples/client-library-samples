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

// [START networkservices_v1_networkservices_wasmpluginversion_delete]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the deleteWasmPluginVersion method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} wasmPluginId - The caller-specified identifier of the parent WasmPlugin (for example, 'example-wasm-plugin').
 * @param {string} locationId - The location of the WasmPlugin resource (for example, 'global').
 * @param {string} wasmPluginVersionId - The caller-specified identifier of the WasmPluginVersion to delete. Do not use version aliases (such as 'latest').
 */
async function deleteWasmPluginVersion(projectId, wasmPluginId, locationId, wasmPluginVersionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/wasmPlugins/${wasmPluginId}/versions/${wasmPluginVersionId}`;

    const [operation] = await client.deleteWasmPluginVersion({
      name,
    });
    console.log(`Operation initiated: ${operation.name}`);

    // DeleteWasmPluginVersion is a long-running operation; wait for it to complete.
    await operation.promise();
    console.log(`Successfully deleted WasmPluginVersion: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: WasmPluginVersion not found (projectId=${projectId}, locationId=${locationId}, wasmPluginId=${wasmPluginId}, wasmPluginVersionId=${wasmPluginVersionId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (projectId=${projectId}, locationId=${locationId}, wasmPluginId=${wasmPluginId}, wasmPluginVersionId=${wasmPluginVersionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete WasmPluginVersion (projectId=${projectId}, locationId=${locationId}, wasmPluginId=${wasmPluginId}, wasmPluginVersionId=${wasmPluginVersionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteWasmPluginVersion };
// [END networkservices_v1_networkservices_wasmpluginversion_delete]