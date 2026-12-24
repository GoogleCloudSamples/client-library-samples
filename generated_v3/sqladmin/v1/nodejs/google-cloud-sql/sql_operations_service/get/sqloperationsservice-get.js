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

// [START sqladmin_v1_sqloperationsservice_get]
'use strict';

const {SqlOperationsServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlOperationsServiceClient({fallback: true});

/**
 * Retrieves the status and details of a Cloud SQL instance operation.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} operationId - The server-generated instance operation ID (for example, '12345678-abcd-1234-ef01-123456789abc').
 */
async function get(projectId, operationId) {
  try {
    const request = {
      project: projectId,
      operation: operationId,
    };

    const [response] = await client.get(request);

    console.log(`Operation Name: ${response.name}`);
    console.log(`Status: ${response.status}`);
    console.log(`Operation Type: ${response.operationType}`);
    console.log(`Target Instance: ${response.targetId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Operation not found: ${operationId}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing operation: ${operationId}`);
    } else {
      console.error(`API error retrieving operation: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1_sqloperationsservice_get]