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

// [START sqladmin_v1_sqlinstancesservice_reset_ssl_config]
'use strict';

const {SqlInstancesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

// Ensure POST resetSslConfig sends an empty JSON object "{}" rather than '""' in REST fallback mode.
const resetSslConfigRpc = client._protos
  .lookupService('google.cloud.sql.v1.SqlInstancesService')
  .methods.ResetSslConfig;
for (const option of resetSslConfigRpc.parsedOptions || []) {
  if (option['(google.api.http)']) {
    option['(google.api.http)'].body = '*';
  }
}

/**
 * Resets the SSL configuration for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function resetSslConfig(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    let [operation] = await client.resetSslConfig(request);
    console.log(`Reset SSL configuration operation initiated: ${operation.name}`);

    // Poll the long-running operation until completion
    while (operation.status !== 'DONE') {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [operation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (operation.error) {
      const errorDetails = operation.error.errors?.[0]?.message || 'Operation failed';
      throw new Error(`Operation failed: ${errorDetails}`);
    }

    console.log(`SSL configuration reset completed for instance: ${instanceId}`);
    console.log(`Operation name: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
    if (operation.operationType) {
      console.log(`Operation type: ${operation.operationType}`);
    }
  } catch (err) {
    console.error(`error: failed to reset SSL config for project=${projectId} instance=${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { resetSslConfig };
// [END sqladmin_v1_sqlinstancesservice_reset_ssl_config]