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

// [START sqladmin_v1_sqlinstancesservice_verify_external_sync_settings]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Verifies external sync settings for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID of the external sync replica. Does not include the project ID.
 */
async function verifyExternalSyncSettings(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      syncMode: 'ONLINE',
      verifyConnectionOnly: false,
    };

    const [response] = await client.verifyExternalSyncSettings(request);

    if (response.errors && response.errors.length > 0) {
      console.log(`Verification completed with ${response.errors.length} issue(s):`);
      for (const error of response.errors) {
        console.log(`- [${error.type}]: ${error.detail}`);
      }
    } else {
      console.log(`External sync settings verification passed for instance: ${instanceId}`);
    }
  } catch (err) {
    console.error(`error: verifyExternalSyncSettings failed (project=${projectId}, instance=${instanceId}): ${err.message}`);
    throw err;
  }
}

module.exports = { verifyExternalSyncSettings };
// [END sqladmin_v1_sqlinstancesservice_verify_external_sync_settings]