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

// [START sqladmin_v1beta4_sqlinstancesservice_truncate_log]
'use strict';

const {v1beta4} = require('@google-cloud/sql');

const client = new v1beta4.SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Truncates a MySQL general or slow log table on a Cloud SQL instance.
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. Must be an existing MySQL instance.
 */
async function truncateLog(projectId, instanceId) {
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

  try {
    const [operation] = await client.truncateLog(request);
    console.log(`Truncate log operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: truncateLog failed for project=${projectId} instance=${instanceId} (code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { truncateLog };
// [END sqladmin_v1beta4_sqlinstancesservice_truncate_log]