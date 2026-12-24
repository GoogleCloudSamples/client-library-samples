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

// [START osconfig_v1_osconfigzonalservice_ospolicyassignmentreports_list]

const {OsConfigZonalServiceClient} = require('@google-cloud/os-config');
const {status} = require('@grpc/grpc-js');

const client = new OsConfigZonalServiceClient();

/**
 * Lists OS policy assignment reports for VM instances in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Compute Engine zone where the VM instances reside (for example, 'us-central1-a').
 */
async function listOsPolicyAssignmentReports(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/-/osPolicyAssignments/-`;
    const request = {
      parent,
    };

    const [response] = await client.listOSPolicyAssignmentReports(request);
    const reports = Array.isArray(response)
      ? response
      : response.osPolicyAssignmentReports || [];

    if (reports.length === 0) {
      console.log('No OS policy assignment reports found.');
      return;
    }

    for (const report of reports) {
      console.log(`OS Policy Assignment Report: ${report.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the project and location exist and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that the credentials have permission to view OS policy assignment reports: ${err.message}`
      );
    } else {
      console.error(
        `Error: listOSPolicyAssignmentReports request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END osconfig_v1_osconfigzonalservice_ospolicyassignmentreports_list]

module.exports = { listOsPolicyAssignmentReports };