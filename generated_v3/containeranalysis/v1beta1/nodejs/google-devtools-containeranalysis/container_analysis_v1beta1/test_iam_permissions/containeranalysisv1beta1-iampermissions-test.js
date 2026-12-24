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

// [START containeranalysis_v1beta1_containeranalysisv1beta1_test_iam_permissions]
'use strict';

const {ContainerAnalysisV1Beta1Client} = require('@google-cloud/containeranalysis').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new ContainerAnalysisV1Beta1Client();

/**
 * Use the testIamPermissions method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} noteId - The ID of the Container Analysis note.
 */
async function testIamPermissions(projectId, noteId) {
  try {
    // Construct the note resource name using the projects/{project_id}/notes/{note_id} format
    const resource = `projects/${projectId}/notes/${noteId}`;
    const permissions = [
      'containeranalysis.notes.getIamPolicy',
      'containeranalysis.notes.setIamPolicy',
    ];

    const request = {
      resource,
      permissions,
    };

    const [response] = await client.testIamPermissions(request);

    console.log(`Tested permissions for resource: ${resource}`);
    if (response.permissions && response.permissions.length > 0) {
      console.log(`Allowed permissions: ${response.permissions.join(', ')}`);
    } else {
      console.log('No specified permissions are granted.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, noteId=${noteId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, noteId=${noteId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, noteId=${noteId}): ${err.message}`);
    } else {
      console.error(`error: API error (projectId=${projectId}, noteId=${noteId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { testIamPermissions };
// [END containeranalysis_v1beta1_containeranalysisv1beta1_test_iam_permissions]