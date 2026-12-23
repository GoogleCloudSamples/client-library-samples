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

// [START sqladmin_v1beta4_sqloperationsservice_list]
'use strict';

const {v1beta4} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new v1beta4.SqlOperationsServiceClient({fallback: true});

/**
 * Lists Cloud SQL instance operations for a project or a specific instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID to filter operations for, excluding the project ID.
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
    };
    if (instanceId) {
      request.instance = instanceId;
    }

    const [response] = await client.list(request);
    const operations = response.items || [];
    for (const operation of operations) {
      console.log(`Operation: ${operation.name}`);
      console.log(`Operation Type: ${operation.operationType}`);
      console.log(`Status: ${operation.status}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for projectId=${projectId}, instanceId=${instanceId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for projectId=${projectId}, instanceId=${instanceId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for projectId=${projectId}, instanceId=${instanceId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list operations for projectId=${projectId}, instanceId=${instanceId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1beta4_sqloperationsservice_list]