# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

import os
import sys

from speech_streamingrecognize import streaming_recognize

# Support environment variables with optional CLI argument overrides
language_code = os.environ.get("LANGUAGE_CODE") or (sys.argv[1] if len(sys.argv) > 1 else None)
if language_code:
    language_code = language_code.strip("'\"")
if not language_code:
    language_code = ""

audio_content = os.environ.get("AUDIO_CONTENT") or (sys.argv[2] if len(sys.argv) > 2 else None)
if audio_content:
    audio_content = audio_content.strip("'\"")
if not audio_content:
    audio_content = ""


if __name__ == "__main__":
    streaming_recognize(language_code, audio_content)

