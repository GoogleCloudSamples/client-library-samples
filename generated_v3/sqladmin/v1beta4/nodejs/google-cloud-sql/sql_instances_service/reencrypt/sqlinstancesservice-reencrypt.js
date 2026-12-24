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

// [START sqladmin_v1beta4_sqlinstancesservice_reencrypt]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Re-encrypts a Cloud SQL instance with the latest CMEK key version.
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. This does not include the project ID. It must start with a lowercase letter and contain only lowercase letters, numbers, and hyphens.
 */
async function reencrypt(projectId, instanceId) {
  try {
    // Configure backup re-encryption so the REST request body serializes as a JSON object.
    const body = {
      backupReencryptionConfig: {
        backupType: 'AUTOMATED',
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.reencrypt(request);
    console.log(`Re-encryption operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: Failed to reencrypt Cloud SQL instance ${instanceId} in project ${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { reencrypt };
// [END sqladmin_v1beta4_sqlinstancesservice_reencrypt]