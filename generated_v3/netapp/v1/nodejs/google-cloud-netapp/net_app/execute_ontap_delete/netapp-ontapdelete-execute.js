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

// [START netapp_v1_netapp_execute_ontap_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient({fallback: 'rest'});

/**
 * Executes an ONTAP DELETE API call against a Google Cloud NetApp StoragePool.
 *
 * @param {string} locationId - The Google Cloud location (region) of the storage pool.
 * @param {string} storagePoolId - The resource ID of the NetApp StoragePool.
 * @param {string} ontapResourcePath - The ONTAP REST API resource path to delete (for example, 'api/storage/volumes/12345678-1234-1234-1234-123456789abc').
 * @param {string} projectNumber - The Google Cloud project number.
 */
async function executeOntapDelete(locationId, storagePoolId, ontapResourcePath, projectNumber) {
  try {
    const ontapPath = `projects/${projectNumber}/locations/${locationId}/storagePools/${storagePoolId}/ontap/${ontapResourcePath}`;

    const request = {
      ontapPath,
    };

    const [response] = await client.executeOntapDelete(request);
    console.log('ONTAP DELETE executed successfully.');
    console.log(`Response body: ${JSON.stringify(response.body || response)}`);
  } catch (err) {
    console.error(
      `error: failed to execute ONTAP DELETE for project ${projectNumber}, location ${locationId}, storagePool ${storagePoolId}, path ${ontapResourcePath}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { executeOntapDelete };
// [END netapp_v1_netapp_execute_ontap_delete]