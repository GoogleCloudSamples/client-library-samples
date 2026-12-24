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

// [START sqladmin_v1_sqlinstancesservice_truncate_log]
'use strict';

const {SqlInstancesServiceClient, SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Truncates the MySQL general query log table for a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID hosting the Cloud SQL instance.
 * @param {string} instanceId - Cloud SQL for MySQL instance ID.
 */
async function truncateLog(projectId, instanceId) {
  try {
    const body = {
      truncateLogContext: {
        logType: 'MYSQL_GENERAL_TABLE',
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    let [operation] = await client.truncateLog(request);

    // Cloud SQL operations are asynchronous; poll until completion.
    while (operation.status !== 'DONE' && operation.status !== 3) {
      await new Promise((resolve) => setTimeout(resolve, 5000));
      [operation] = await operationsClient.get({
        project: projectId,
        operation: operation.name,
      });
    }

    if (operation.error) {
      throw new Error(`Truncate log operation ${operation.name} failed: ${JSON.stringify(operation.error)}`);
    }

    console.log(`Instance ID: ${instanceId}`);
    console.log(`Operation ID: ${operation.name}`);
    console.log(`Operation Status: ${operation.status}`);
    console.log(`Operation Type: ${operation.operationType}`);
  } catch (err) {
    console.error(`error: failed to truncate log for project ${projectId} instance ${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { truncateLog };
// [END sqladmin_v1_sqlinstancesservice_truncate_log]