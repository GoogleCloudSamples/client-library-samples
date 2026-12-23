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

// [START sqladmin_v1_sqlinstancesservice_pre_check_major_version_upgrade]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Run a major version upgrade pre-check for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 */
async function preCheckMajorVersionUpgrade(projectId, instanceId) {
  try {
    const body = {
      preCheckMajorVersionUpgradeContext: {
        targetDatabaseVersion: 'POSTGRES_15',
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [response] = await client.preCheckMajorVersionUpgrade(request);
    console.log('Pre-check major version upgrade completed.');
    console.log(`Response: ${JSON.stringify(response, null, 2)}`);
  } catch (err) {
    console.error(`error: failed to pre-check major version upgrade for project=${projectId} instance=${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { preCheckMajorVersionUpgrade };
// [END sqladmin_v1_sqlinstancesservice_pre_check_major_version_upgrade]