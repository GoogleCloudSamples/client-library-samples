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

// [START cloudkms_v1_autokey_keyhandles_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	kms "cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
	"google.golang.org/api/iterator"
)

// listKeyHandles retrieves and lists Autokey key handles for a location.
func listKeyHandles(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := kms.NewAutokeyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating AutokeyClient: %w", err)
	}
	defer client.Close()

	req := &kmspb.ListKeyHandlesRequest{
		Parent: parent,
	}

	it := client.ListKeyHandles(ctx, req)
	for {
		keyHandle, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing key handles in project %q and location %q: %w", projectID, locationID, err)
		}

		fmt.Fprintf(w, "Key handle: %s\n", keyHandle.GetName())
	}

	return nil
}

// [END cloudkms_v1_autokey_keyhandles_list]