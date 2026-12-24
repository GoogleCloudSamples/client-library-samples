// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START apikeys_v2_apikeys_lookup_key]

import (
	"context"
	"fmt"
	"io"

	apikeys "cloud.google.com/go/apikeys/apiv2"
	apikeyspb "cloud.google.com/go/apikeys/apiv2/apikeyspb"
)

// lookupKey retrieves the resource name and parent project of an API key using its key string value.
func lookupKey(ctx context.Context, w io.Writer, keyString string) error {
	client, err := apikeys.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &apikeyspb.LookupKeyRequest{
		KeyString: keyString,
	}

	resp, err := client.LookupKey(ctx, req)
	if err != nil {
		return fmt.Errorf("looking up key %q: %w", keyString, err)
	}

	fmt.Fprintf(w, "Successfully looked up key: %s (Parent: %s)\n", resp.GetName(), resp.GetParent())

	return nil
}

// [END apikeys_v2_apikeys_lookup_key]