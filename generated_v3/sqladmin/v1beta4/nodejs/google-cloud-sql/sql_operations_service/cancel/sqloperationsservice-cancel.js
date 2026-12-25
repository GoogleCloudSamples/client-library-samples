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

// [START sqladmin_v1beta4_sqloperationsservice_cancel]
'use strict';

const {google} = require('googleapis');

/**
 * Cancel an in-progress Cloud SQL operation.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL operation.
 * @param {string} operationId - The server-generated operation ID of the Cloud SQL operation to cancel.
 */
async function cancel(projectId, operationId) {
  try {
    const auth = new google.auth.GoogleAuth({
      scopes: ['https://www.googleapis.com/auth/cloud-platform'],
    });
    const sqladmin = google.sqladmin({version: 'v1beta4', auth});

    // Attempt to cancel the ongoing Cloud SQL operation.
    await sqladmin.operations.cancel({
      project: projectId,
      operation: operationId,
    });
    console.log(`Cancelled operation: ${operationId}`);
  } catch (err) {
    console.error(`error: failed to cancel operation ${operationId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { cancel };
// [END sqladmin_v1beta4_sqloperationsservice_cancel]