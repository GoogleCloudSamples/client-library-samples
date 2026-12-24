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

// [START generativelanguage_v1_generativeservice_generate_content]

const {GenerativeServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();

/**
 * Use the generateContent method
 *
 * @param {string} modelId - Server-generated identifier of the Model to use for generating content. Read from an existing Model resource.
 */
async function generateContent(modelId) {
  try {
    const model = `models/${modelId}`;
    const parts = [{text: 'Explain machine learning in one sentence.'}];
    const contents = [{role: 'user', parts}];

    const request = {
      model,
      contents,
    };

    const [response] = await client.generateContent(request);

    const candidate = response.candidates?.[0];
    const generatedText = candidate?.content?.parts?.[0]?.text;
    console.log(`Generated text: ${generatedText}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the model ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: GenerateContent request failed for model ${modelId}: ${err.message}`
    );
  }
}

// [END generativelanguage_v1_generativeservice_generate_content]

module.exports = { generateContent };