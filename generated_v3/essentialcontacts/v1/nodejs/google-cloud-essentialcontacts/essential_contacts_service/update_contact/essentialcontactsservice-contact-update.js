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

// [START essentialcontacts_v1_essentialcontactsservice_contact_update]

const {EssentialContactsServiceClient} = require('@google-cloud/essential-contacts');
const {status} = require('@grpc/grpc-js');

const client = new EssentialContactsServiceClient();

/**
 * Use the updateContact method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} contactId - The server-generated ID of the contact to update.
 */
async function updateContact(projectId, contactId) {
  try {
    const contact = {
      name: `projects/${projectId}/contacts/${contactId}`,
      languageTag: 'en',
    };
    const updateMask = {
      paths: ['language_tag'],
    };

    const [response] = await client.updateContact({
      contact,
      updateMask,
    });

    console.log(`Updated contact: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the contact exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateContact request failed for contact ${contactId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END essentialcontacts_v1_essentialcontactsservice_contact_update]

module.exports = { updateContact };