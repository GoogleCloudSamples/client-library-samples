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

// [START sqladmin_v1_sqloperationsservice_list]
'use strict';

const {SqlOperationsServiceClient} = require('@google-cloud/sql');

const client = new SqlOperationsServiceClient({fallback: true});

/**
 * Lists Cloud SQL instance operations for a project or a specific instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL operations.
 * @param {string} [instanceId] - The Cloud SQL instance ID to filter operations for, excluding the project ID.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
    };

    if (instanceId) {
      request.instance = instanceId;
    }

    // Retrieve operations matching the project and optional instance filter
    const [response] = await client.list(request);
    const operations = response.items;

    if (!operations || operations.length === 0) {
      console.log('No operations found.');
      return;
    }

    for (const operation of operations) {
      const startTime =
        operation.startTime && operation.startTime.seconds
          ? new Date(Number(operation.startTime.seconds) * 1000).toISOString()
          : operation.startTime || 'N/A';
      console.log(`Operation Name: ${operation.name}`);
      console.log(`Operation Type: ${operation.operationType}`);
      console.log(`Start Time: ${startTime}`);
      console.log(`Status: ${operation.status}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list Cloud SQL operations for project "${projectId}" and instance "${instanceId || ''}": ${err.message}`
    );
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1_sqloperationsservice_list]