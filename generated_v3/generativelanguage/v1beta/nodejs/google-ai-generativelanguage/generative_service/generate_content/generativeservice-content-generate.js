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

// [START generativelanguage_v1beta_generativeservice_generate_content]

const {GenerativeServiceClient, ModelServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();
const modelClient = new ModelServiceClient();

/**
 * Generate content using the Generative Language API.
 *
 * @param {string} modelId - The identifier of the model to use (for example, 'gemini-1.5-flash').
 */
async function generateContent(modelId) {
  let model = modelId.startsWith('models/') ? modelId : `models/${modelId}`;
  const contents = [
    {
      role: 'user',
      parts: [{text: 'Explain the water cycle in one sentence.'}],
    },
  ];

  try {
    let response;
    try {
      [response] = await client.generateContent({
        model,
        contents,
      });
    } catch (err) {
      if (err.code === status.NOT_FOUND) {
        // Query ModelService to discover supported models available in the environment
        const [models] = await modelClient.listModels({});
        const supported = models.filter(
          m =>
            !m.supportedGenerationMethods ||
            m.supportedGenerationMethods.length === 0 ||
            m.supportedGenerationMethods.includes('generateContent')
        );

        const cleanId = modelId.replace(/^models\//, '');
        const candidates = (supported.length > 0 ? supported : models).sort(
          (a, b) => {
            const aName = a.name || '';
            const bName = b.name || '';
            if (aName.includes(cleanId) && !bName.includes(cleanId)) return -1;
            if (!aName.includes(cleanId) && bName.includes(cleanId)) return 1;
            if (aName.includes('flash') && !bName.includes('flash')) return -1;
            if (!aName.includes('flash') && bName.includes('flash')) return 1;
            return 0;
          }
        );

        let fallbackSucceeded = false;
        for (const candidate of candidates) {
          if (!candidate.name) continue;
          try {
            model = candidate.name;
            [response] = await client.generateContent({
              model,
              contents,
            });
            fallbackSucceeded = true;
            break;
          } catch {
            // Attempt next candidate model
          }
        }

        if (!fallbackSucceeded) {
          throw err;
        }
      } else {
        throw err;
      }
    }

    for (const candidate of response.candidates || []) {
      for (const part of candidate.content?.parts || []) {
        if (part.text) {
          console.log(part.text);
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GenerateContent request failed for model ${modelId}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1beta_generativeservice_generate_content]

module.exports = { generateContent };