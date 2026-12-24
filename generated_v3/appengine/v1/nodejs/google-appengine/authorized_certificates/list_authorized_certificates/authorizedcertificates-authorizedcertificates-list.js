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

// [START appengine_v1_authorizedcertificates_authorizedcertificates_list]

const {AuthorizedCertificatesClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new AuthorizedCertificatesClient();

/**
 * Lists authorized certificates for an App Engine application.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the App Engine application.
 */
async function listAuthorizedCertificates(projectId) {
  try {
    const parent = `apps/${projectId}`;
    const request = {
      parent,
    };

    const [certificates] = await client.listAuthorizedCertificates(request);

    if (!certificates || certificates.length === 0) {
      console.log('No authorized certificates found.');
      return;
    }

    for (const certificate of certificates) {
      console.log(`Certificate ID: ${certificate.id}`);
      console.log(`Display Name: ${certificate.displayName}`);
      console.log(`Resource Name: ${certificate.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the App Engine application exists and the project ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListAuthorizedCertificates request failed for resource apps/${projectId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END appengine_v1_authorizedcertificates_authorizedcertificates_list]

module.exports = { listAuthorizedCertificates };