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

'use strict';

// [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_changelogentries_list]

const {GDCHardwareManagementClient} = require('@google-cloud/gdchardwaremanagement');
const {status} = require('@grpc/grpc-js');

const client = new GDCHardwareManagementClient();

/**
 * Lists change log entries for a Google Distributed Cloud hardware order.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the order is located.
 * @param {string} orderId - The ID of the order.
 */
async function listChangeLogEntries(projectId, locationId, orderId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/orders/${orderId}`;
    const [entries] = await client.listChangeLogEntries({parent});

    console.log(`Retrieved ${entries.length} change log entries for order ${orderId}.`);
    for (const entry of entries) {
      console.log(`Change log entry: ${entry.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the order exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListChangeLogEntries request failed for order ${orderId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_changelogentries_list]

module.exports = { listChangeLogEntries };