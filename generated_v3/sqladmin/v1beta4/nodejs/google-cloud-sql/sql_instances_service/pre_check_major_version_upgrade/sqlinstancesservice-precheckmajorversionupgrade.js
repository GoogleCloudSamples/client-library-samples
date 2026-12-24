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

// [START sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]
'use strict';

const {
  SqlInstancesServiceClient,
  SqlOperationsServiceClient,
} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Pre-checks a Cloud SQL instance for a major version upgrade.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID (for example, 'example-instance').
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

    let [operation] = await client.preCheckMajorVersionUpgrade(request);

    while (operation.status !== 'DONE' && operation.status !== 3) {
      await new Promise(resolve => setTimeout(resolve, 2000));
      [operation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (operation.error && operation.error.errors && operation.error.errors.length > 0) {
      const msg = operation.error.errors.map(e => `${e.code}: ${e.message}`).join('; ');
      throw new Error(msg);
    }

    console.log(`Instance ID: ${instanceId}`);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Status: ${operation.status}`);
    console.log(
      `Pre-check Context: ${JSON.stringify(operation.preCheckMajorVersionUpgradeContext)}`
    );
  } catch (err) {
    console.error(
      `error: preCheckMajorVersionUpgrade failed for project=${projectId}, instance=${instanceId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = {preCheckMajorVersionUpgrade};
// [END sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]