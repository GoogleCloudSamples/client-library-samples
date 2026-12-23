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

// [START sqladmin_v1beta4_sqlinstancesservice_insert]
'use strict';

const {
  SqlInstancesServiceClient,
  SqlOperationsServiceClient,
} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});
const operationsClient = new SqlOperationsServiceClient({fallback: true});

/**
 * Creates a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The ID of the Cloud SQL instance to create.
 */
async function insert(projectId, instanceId) {
  try {
    const body = {
      name: instanceId,
      databaseVersion: 'MYSQL_8_0',
      region: 'us-central1',
      settings: {
        tier: 'db-n1-standard-1',
      },
    };

    const request = {
      project: projectId,
      body,
    };

    let [op] = await client.insert(request);
    while (op.status !== 'DONE' && op.status !== 3) {
      await new Promise(resolve => setTimeout(resolve, 5000));
      [op] = await operationsClient.get({
        project: projectId,
        operation: op.name,
      });
    }

    if (op.error && op.error.errors && op.error.errors.length > 0) {
      throw new Error(op.error.errors.map(e => e.message).join('; '));
    }

    const [instance] = await client.get({
      project: projectId,
      instance: instanceId,
    });

    console.log(`Instance ID: ${instance.name || instanceId}`);
    if (instance.createTime) {
      const createdAt = instance.createTime.seconds
        ? new Date(Number(instance.createTime.seconds) * 1000).toISOString()
        : instance.createTime;
      console.log(`Creation Date: ${createdAt}`);
    }
    console.log(`Database Version: ${instance.databaseVersion}`);
    console.log(`Region: ${instance.region}`);
    console.log(`State: ${instance.state}`);
  } catch (err) {
    console.error(
      `error: failed to create Cloud SQL instance (project_id=${projectId}, instance_id=${instanceId}): ${err.message || err}`
    );
    throw err;
  }
}

module.exports = {insert};
// [END sqladmin_v1beta4_sqlinstancesservice_insert]