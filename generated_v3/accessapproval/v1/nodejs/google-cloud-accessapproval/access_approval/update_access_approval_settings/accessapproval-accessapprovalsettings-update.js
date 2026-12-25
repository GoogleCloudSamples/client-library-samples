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

// [START accessapproval_v1_accessapproval_accessapprovalsettings_update]
'use strict';

const {AccessApprovalClient} = require('@google-cloud/access-approval');
const {status} = require('@grpc/grpc-js');

const client = new AccessApprovalClient();

/**
 * Updates Access Approval settings for a Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function updateAccessApprovalSettings(projectId) {
  try {
    // Construct the settings object with updated notification emails
    const settings = {
      name: `projects/${projectId}/accessApprovalSettings`,
      notificationEmails: ['example-user@example.com'],
    };

    // Specify the fields to update
    const updateMask = {
      paths: ['notification_emails'],
    };

    const request = {
      settings,
      updateMask,
    };

    const [response] = await client.updateAccessApprovalSettings(request);

    console.log(`Settings name: ${response.name}`);
    console.log(`Notification emails: ${(response.notificationEmails || []).join(', ')}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project ${projectId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project ${projectId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: RPC error [${err.code}] for project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: failed to update access approval settings for project ${projectId}:`, err);
    }
    throw err;
  }
}

module.exports = { updateAccessApprovalSettings };
// [END accessapproval_v1_accessapproval_accessapprovalsettings_update]