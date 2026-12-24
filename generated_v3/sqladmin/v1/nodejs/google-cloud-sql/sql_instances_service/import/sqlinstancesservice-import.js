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

// [START sqladmin_v1_sqlinstancesservice_import]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Imports data into a Cloud SQL instance from a Cloud Storage bucket.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function importInstance(projectId, instanceId) {
  try {
    // The target instance must be in the RUNNABLE state and have read access to the Cloud Storage object.
    const body = {
      importContext: {
        uri: `gs://${projectId}-${instanceId}/dump.sql`,
        database: 'example-database',
        fileType: 'SQL',
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.import(request);
    console.log(`Import operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(`error: Failed to import data into Cloud SQL instance (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    throw err;
  }
}

module.exports = {
  import: importInstance,
  importInstance,
};
// [END sqladmin_v1_sqlinstancesservice_import]