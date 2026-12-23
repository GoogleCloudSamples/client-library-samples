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

// [START oslogin_v1_osloginservice_posixaccount_delete]

const {OsLoginServiceClient} = require('@google-cloud/os-login');
const {status} = require('@grpc/grpc-js');

const client = new OsLoginServiceClient();

/**
 * Use the deletePosixAccount method
 *
 * @param {string} userId - The unique ID for the user, such as an email address or numeric account ID.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deletePosixAccount(userId, projectId) {
  try {
    const name = `users/${userId}/projects/${projectId}`;
    await client.deletePosixAccount({name});
    console.log(`Deleted POSIX account: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the POSIX account exists and the user ID and project ID are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeletePosixAccount request failed for user ${userId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END oslogin_v1_osloginservice_posixaccount_delete]

module.exports = { deletePosixAccount };