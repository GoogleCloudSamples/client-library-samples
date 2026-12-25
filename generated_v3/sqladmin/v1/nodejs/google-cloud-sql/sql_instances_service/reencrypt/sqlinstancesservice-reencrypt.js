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

// [START sqladmin_v1_sqlinstancesservice_reencrypt]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Re-encrypts a CMEK-protected Cloud SQL instance with the latest KMS key version.
 *
 * @param {string} projectId - Project ID that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID.
 */
async function reencrypt(projectId, instanceId) {
  try {
    // Configure backup re-encryption settings alongside instance re-encryption
    const body = {
      backupReencryptionConfig: {
        backupType: 'AUTOMATED',
        backupLimit: 10,
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.reencrypt(request);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Operation Type: ${operation.operationType}`);
    console.log(`Status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to re-encrypt instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {reencrypt};
// [END sqladmin_v1_sqlinstancesservice_reencrypt]